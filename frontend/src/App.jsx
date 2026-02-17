import React, { useEffect } from 'react'
import AOS from 'aos'
import 'aos/dist/aos.css'
import Login from './components/Login'

export default function App() {
  useEffect(()=>{
    AOS.init({
      duration: 1000,
    });
  },[])

  return <Login/>
}
