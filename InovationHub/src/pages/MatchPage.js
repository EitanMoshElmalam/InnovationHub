export default function MatchPage() {

  const [results, setResults] = useState([]);

  const runMatch = async (id) => {
    const res = await api.post(`/match/${id}`);
    setResults(res.data);
  };

  return (
    <div>
      <h2>AI Matching Engine</h2>

      <button onClick={() => runMatch(1)}>
        Run Match
      </button>

      {results.map(r => (
        <div key={r.id}>
          <h3>Score: {r.score}</h3>
          <p>{r.reasoning}</p>
        </div>
      ))}
    </div>
  );
}