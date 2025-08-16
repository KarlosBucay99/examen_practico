/App.js
import React, { useState } from 'react';
import axios from 'axios';

function App() {
  const [capacidad, setCapacidad] = useState('');
  const [proyectos, setProyectos] = useState([{ nombre: '', peso: '', ganancia: '' }]);
  const [resultado, setResultado] = useState(null);
  const [error, setError] = useState('');

  const handleProyectoChange = (i, e) => {
    const nuevos = [...proyectos];
    nuevos[i][e.target.name] = e.target.value;
    setProyectos(nuevos);
  };

  const agregarProyecto = () => setProyectos([...proyectos, { nombre: '', peso: '', ganancia: '' }]);
  const eliminarProyecto = i => setProyectos(proyectos.filter((_, idx) => idx !== i));

  const limpiar = () => {
    setCapacidad('');
    setProyectos([{ nombre: '', peso: '', ganancia: '' }]);
    setResultado(null);
    setError('');
  };

  const calcular = async () => {
    setError('');
    try {
      const objetos = proyectos.map(p => ({
        nombre: p.nombre,
        peso: parseInt(p.peso),
        ganancia: parseInt(p.ganancia)
      }));
      const res = await axios.post('http://localhost:8085/optimizar', { capacidad: parseInt(capacidad), objetos });
      setResultado(res.data);
    } catch (err) {
      setResultado(null);
      setError(err.response?.data || 'Error de conexión');
    }
  };

  return (
    <div style={{ maxWidth: 600, margin: 'auto' }}>
      <h2>Optimizador de Inversiones</h2>
      <label>Capacidad: <input type="number" value={capacidad} onChange={e => setCapacidad(e.target.value)} /></label>
      <h3>Proyectos</h3>
      {proyectos.map((p, i) => (
        <div key={i} style={{ display: 'flex', gap: 8, marginBottom: 4 }}>
          <input name="nombre" placeholder="Nombre" value={p.nombre} onChange={e => handleProyectoChange(i, e)} />
          <input name="peso" type="number" placeholder="Costo" value={p.peso} onChange={e => handleProyectoChange(i, e)} />
          <input name="ganancia" type="number" placeholder="Ganancia" value={p.ganancia} onChange={e => handleProyectoChange(i, e)} />
          {proyectos.length > 1 && <button onClick={() => eliminarProyecto(i)}>Eliminar</button>}
        </div>
      ))}
      <button onClick={agregarProyecto}>Agregar Proyecto</button>
      <button onClick={calcular}>Calcular</button>
      <button onClick={limpiar}>Limpiar</button>
      {error && <div style={{ color: 'red' }}>{error}</div>}
      {resultado && (
        <div style={{ marginTop: 16, border: '1px solid #ccc', padding: 12 }}>
          <h4>Resultados</h4>
          <table border="1" cellPadding="4">
            <thead>
              <tr><th>Seleccionados</th><th>Ganancia total</th><th>Peso total</th></tr>
            </thead>
            <tbody>
              <tr>
                <td>{resultado.seleccionados.join(', ')}</td>
                <td>{resultado.ganancia_total}</td>
                <td>{resultado.peso_total}</td>
              </tr>
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}

export default App;