import { useState, useEffect } from 'react'

function App() {

    const [films, setFilms] = useState([])
        useEffect(() => {
            fetch('http://localhost:8080/api/films/popular')
                .then(res => {
                    if (!res.ok) {
                        return res.json().then(problem => {
                            throw new Error(problem.detail)
                        })
                    }
                    return res.json()
                })
                .then(data => {
                    setFilms(data.films)
                    setLoading(false)
                })
                .catch(err => {
                    setError(err.message)
                    setLoading(false)
                    console.error(err)
                })
        }, [])

    const [loading, setLoading] = useState(true)
    const [error, setError] = useState(null)
    return (
    <div>
        {loading && <p>Loading...</p>}
        {error && <p style={{color: 'red'}}>Error: {error}</p>}
        {films.map(film => ( //dizinin her elemanını bir JSX parçasına çevir
            <div key={film.id}>
                <img src={film.posterUrl} alt={film.title} width="150"/>
                <p>{film.title}</p>
            </div>
        ))}
    </div>
    )
}

export default App
