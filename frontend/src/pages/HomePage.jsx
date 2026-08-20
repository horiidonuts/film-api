import {useState, useEffect} from 'react'
import {getPopular, searchFilms} from "../api/filmApi";
import FilmCard from "../components/FilmCard.jsx";

function HomePage() {

    const [films, setFilms] = useState([])

    function loadPopular() {
        setLoading(true)
        setError(null)

        getPopular()
            .then(data => {
                setFilms(data.films)
                setLoading(false)
            })
            .catch(err => {
                setError(err.message)
                setLoading(false)
            })
    }

    useEffect(() => {
        getPopular()
            .then(data => {
                setFilms(data.films)
                setLoading(false)
            })
            .catch(err => {
                setError(err.message)
                setLoading(false)
            })
    }, [])

    const [loading, setLoading] = useState(true)
    const [error, setError] = useState(null)
    const [query, setQuery] = useState('')
    const [searched, setSearched] = useState(false)

    function handleSearch() {
        if (!query.trim()) return

        setLoading(true)
        setError(null)

        searchFilms(query)
            .then(data => {
                setFilms(data.films)
                setSearched(true)
                setLoading(false)
            })
            .catch(err => {
                setError(err.message)
                setLoading(false)
            })
    }

    function handleClear() {
        setQuery('')
        setSearched(false)
        loadPopular()
    }

    return (
        <div>
            <input
                type="text"
                value={query}
                onChange={e => setQuery(e.target.value)}
                placeholder="Aradığınız film..."
            />
            <button onClick={handleSearch}>Ara</button>
            {searched && <button onClick={handleClear}>Aramayı Temizle</button>}
            <h2>{searched ? 'Arama sonuçları:' : 'Popüler Filmler'}</h2>

            {loading && <p>Loading...</p>}
            {error && <p style={{color: 'red'}}>Error: {error}</p>}
            {films.map(film => (
                <FilmCard key={film.id} film={film}/>
            ))}
        </div>
    )
}

export default HomePage
