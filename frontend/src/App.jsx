import {useState} from "react";
const API=import.meta.env.VITE_API_BASE_URL||"http://localhost:8080";
export default function App(){
 const [mode,setMode]=useState("login"),[userId,setUserId]=useState(""),[password,setPassword]=useState(""),[confirm,setConfirm]=useState(""),[error,setError]=useState(""),[message,setMessage]=useState(""),[loading,setLoading]=useState(false);
 const signup=mode==="signup";
 function changeMode(next){setMode(next);setError("");setMessage("");setPassword("");setConfirm("");}
 async function submit(e){e.preventDefault();setError("");setMessage("");const id=userId.trim();
  if(id.length<3||id.length>30){setError("User ID must be 3–30 characters.");return;}
  if(password.length<8||password.length>72){setError("Password must be 8–72 characters.");return;}
  if(signup&&password!==confirm){setError("Passwords do not match.");return;}
  setLoading(true);
  try{const r=await fetch(API+"/api/auth/"+(signup?"signup":"login"),{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify({userId:id,password})});const data=await r.json().catch(()=>({}));
   if(!r.ok)throw new Error(data.message||"Unable to complete request.");
   if(data.token)sessionStorage.setItem("privychat_token",data.token);
   if(signup){changeMode("login");setMessage("Account created successfully. You can now log in.");}else setMessage("Welcome back, "+id+"!");
  }catch(err){setError(err.message||"Unable to connect to the server.");}finally{setLoading(false);}
 }
 return <main className="shell"><header className="top"><a className="brand" href="/"><b>P</b> privy<span>chat</span></a><small>● &nbsp;Private space, simple sign in</small></header>
 <section className="layout"><div className="intro"><div className="eyebrow">✦ &nbsp; YOUR SPACE. YOUR IDENTITY.</div><h1>A quieter place<br/>to <em>connect.</em></h1><p>Create your account or sign in to continue to PrivyChat.</p><div className="feature">✧ &nbsp; Designed with privacy in mind</div></div>
 <div className="card"><div className="heading"><b>P</b><div><h2>{signup?"Create your account":"Welcome back"}</h2><p>{signup?"Choose your unique identity to get started.":"Enter your details to sign in."}</p></div></div>
 <div className="tabs"><button className={!signup?"active":""} onClick={()=>changeMode("login")} type="button">Log in</button><button className={signup?"active":""} onClick={()=>changeMode("signup")} type="button">Sign up</button></div>
 <form onSubmit={submit}><label htmlFor="uid">User ID</label><input id="uid" value={userId} onChange={e=>setUserId(e.target.value)} autoComplete="username" minLength="3" maxLength="30" placeholder="Enter your unique User ID" required/>
 <label htmlFor="pwd">Password</label><input id="pwd" type="password" value={password} onChange={e=>setPassword(e.target.value)} autoComplete={signup?"new-password":"current-password"} placeholder="At least 8 characters" required/>
 {signup&&<><label htmlFor="confirm">Confirm password</label><input id="confirm" type="password" value={confirm} onChange={e=>setConfirm(e.target.value)} autoComplete="new-password" placeholder="Enter password again" required/></>}
 {error&&<div className="alert error" role="alert">{error}</div>}{message&&<div className="alert success" role="status">{message}</div>}
 <button className="submit" disabled={loading}>{loading?"Please wait…":signup?"Create account →":"Log in →"}</button></form>
 <p className="switch">{signup?"Already have an account?":"New to PrivyChat?"}<button onClick={()=>changeMode(signup?"login":"signup")} type="button">{signup?" Log in":" Create an account"}</button></p><div className="foot">⌑ &nbsp;Your password is securely protected.</div></div></section>
 <footer>© {new Date().getFullYear()} PrivyChat · Phase 1: Account access</footer></main>;
}