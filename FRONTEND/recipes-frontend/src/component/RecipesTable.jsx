import React, { useEffect, useState, useMemo } from 'react'
import { api } from '../api'
import RatingStars from './RatingStars'
import Drawer from './Drawer'

export default function RecipesTable() {
  const [data, setData] = useState([])
  const [page, setPage] = useState(1)
  const [limit, setLimit] = useState(15)
  const [total, setTotal] = useState(0)
  const [filters, setFilters] = useState({ title:'', cuisine:'', rating:'', total_time:'', calories:'' })
  const [selected, setSelected] = useState(null)
  const [drawerOpen, setDrawerOpen] = useState(false)
  const hasFilters = useMemo(()=> Object.values(filters).some(v => v && String(v).trim() !== ''), [filters])

  useEffect(() => {
    if (hasFilters) {
      api.get('/recipes/search', { params: filters }).then(res => {
        setData(res.data.data || [])
        setTotal((res.data.data || []).length)
      }).catch(()=> setData([]))
      return
    }
    api.get('/recipes', { params: { page, limit } })
      .then(res => {
        setData(res.data.data || [])
        setTotal(res.data.total || 0)
      }).catch(()=> setData([]))
  }, [page, limit, filters])

  return (
    <div style={{padding:24, maxWidth:1100, margin:'0 auto'}}>
      <h2>Recipes</h2>
      <div style={{display:'flex', gap:8, marginBottom:12, flexWrap:'wrap'}}>
        <input placeholder="Title contains" value={filters.title} onChange={e=>setFilters({...filters, title:e.target.value})} />
        <input placeholder="Cuisine equals" value={filters.cuisine} onChange={e=>setFilters({...filters, cuisine:e.target.value})} />
        <input placeholder="Rating e.g. >=4.5" value={filters.rating} onChange={e=>setFilters({...filters, rating:e.target.value})} />
        <input placeholder="Total time e.g. <=60" value={filters.total_time} onChange={e=>setFilters({...filters, total_time:e.target.value})} />
        <input placeholder="Calories e.g. <=400" value={filters.calories} onChange={e=>setFilters({...filters, calories:e.target.value})} />
        <select value={limit} onChange={e=>setLimit(Number(e.target.value))}><option>15</option><option>25</option><option>50</option></select>
        <button onClick={()=>setFilters({ title:'', cuisine:'', rating:'', total_time:'', calories:'' })}>Clear</button>
      </div>

      {data.length === 0 ? (
        <div style={{padding:40, textAlign:'center', color:'#64748b'}}>{hasFilters ? 'No results found' : 'No data'}</div>
      ) : (
        <table style={{width:'100%', borderCollapse:'collapse'}}>
          <thead><tr style={{textAlign:'left'}}><th>Title</th><th>Cuisine</th><th>Rating</th><th>Total Time</th><th>Serves</th></tr></thead>
          <tbody>
            {data.map(r => (
              <tr key={r.id} style={{cursor:'pointer'}} onClick={()=>{ setSelected(r); setDrawerOpen(true) }}>
                <td style={{maxWidth:340, overflow:'hidden', textOverflow:'ellipsis', whiteSpace:'nowrap'}} title={r.title}>{r.title}</td>
                <td>{r.cuisine || '—'}</td>
                <td><RatingStars value={r.rating} /></td>
                <td>{r.total_time ?? '—'}</td>
                <td>{r.serves || '—'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}

      {!hasFilters && data.length > 0 && (
        <div style={{marginTop:12, display:'flex', alignItems:'center', gap:8}}>
          <button onClick={()=>setPage(p=>Math.max(1,p-1))} disabled={page===1}>Prev</button>
          <span>Page {page} · Total {total}</span>
          <button onClick={()=>setPage(p=>p+1)} disabled={(page*limit) >= total}>Next</button>
        </div>
      )}

      <Drawer open={drawerOpen} onClose={()=>setDrawerOpen(false)} recipe={selected} />
    </div>
  )
}
