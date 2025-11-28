import './App.css'
import {BrowserRouter, Route, Routes} from "react-router-dom";
import MainPage from "./Pages/MainPage.tsx";

function App() {

  return (
    <BrowserRouter>
      <Routes>
        <Route element={<MainPage/>} path={"/"}/>
      </Routes>

    </BrowserRouter>
  )
}

export default App
