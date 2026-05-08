import { Link } from "react-router-dom";

export default function Sidebar() {
  return (
    <div className="sidebar">
      <Link to="/">Dashboard</Link>
      <Link to="/create">Create Invention</Link>
      <Link to="/manufacturers">Manufacturers</Link>
    </div>
  );
}