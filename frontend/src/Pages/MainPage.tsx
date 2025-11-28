import {useState} from "react";
import axios from "axios";

export default function MainPage() {
    const [name, setName] = useState<string>("")
    const [id, setId] = useState<number>(0)
    const [data, setData] = useState<string>("")

    const addName = () => {
        axios.post("http://localhost:8080/add", {name: name}).then(res => console.log(res.data));
        setName("");
    }

    const getNameById = () => {
        axios.get(`http://localhost:8080/get/${id}`).then(res => setData(res.data));
        setId(0);
    }

    return (
        <>
            <h1>main page</h1>

            <input value={name} type={"text"} placeholder={"name"} onChange={(e) => setName(e.target.value)}/>
            <button onClick={addName}>add {name}</button>

            <input type={"number"} onChange={(e) => setId(Number(e.target.value))}/>
            <button onClick={getNameById}>get</button>
            <p>{data}</p>
        </>
    )
}