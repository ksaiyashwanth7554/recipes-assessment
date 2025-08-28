export default function Drawer({ open, onClose, recipe }) {
  return (
    <div style={{
      position: 'fixed', right: 0, top: 0, height: '100vh',
      width: open ? 420 : 0, background: '#fff', boxShadow: '-8px 0 24px rgba(0,0,0,.08)',
      overflow: 'hidden', transition: 'width .25s'
    }}>
      {recipe && open && (
        <div style={{padding:16}}>
          <div style={{display:'flex', justifyContent:'space-between'}}>
            <div>
              <h3 style={{margin:0}}>{recipe.title}</h3>
              <div style={{color:'#666'}}>{recipe.cuisine}</div>
            </div>
            <button onClick={onClose}>Close</button>
          </div>

          <p>{recipe.description || '—'}</p>

          <details open>
            <summary>Total Time: {recipe.total_time ?? '—'} mins</summary>
            <div>Prep: {recipe.prep_time ?? '—'} mins</div>
            <div>Cook: {recipe.cook_time ?? '—'} mins</div>
          </details>

          <h4>Nutrition</h4>
          <table>
            <tbody>
              {['calories','carbohydrateContent','cholesterolContent','fiberContent','proteinContent','saturatedFatContent','sodiumContent','sugarContent','fatContent']
                .map(k => <tr key={k}><td style={{paddingRight:8}}>{k}</td><td>{(recipe.nutrients && recipe.nutrients[k]) || '—'}</td></tr>)}
            </tbody>
          </table>
        </div>
      )}
    </div>
  )
}
