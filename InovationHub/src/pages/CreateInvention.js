export default function CreateInvention() {

  const [data, setData] = useState({});

  const save = async () => {
    await api.post("/inventions", data);
    alert("Created");
  };

  return (
    <div>
      <h2>Create New Invention</h2>

      <input placeholder="Name"
        onChange={e => setData({...data, name: e.target.value})} />

      <select onChange={e => setData({...data, category: e.target.value})}>
        <option>Tech</option>
        <option>Food</option>
        <option>Industrial</option>
      </select>

      <textarea placeholder="Description"
        onChange={e => setData({...data, description: e.target.value})} />

      <button onClick={save}>Submit</button>
    </div>
  );
}