function FilmCard({film}) {
    return (
        <div>
            <img src={film.posterUrl} alt={film.title} width="150"/>
            <p>{film.title}</p>
        </div>
    )
}

export default FilmCard