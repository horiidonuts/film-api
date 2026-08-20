const BASE_URL = 'http://localhost:8080/api'

async function handleResponse(res) { //
    if (!res.ok) {
        const problem = await res.json()
        throw new Error(problem.detail)
    }
    return res.json()
}

//export: baska dosyadan import edilebilir yap
export async function getPopular() {
    const res = await fetch(`${BASE_URL}/films/popular`)
    return handleResponse(res)
}

export async function searchFilms(query) {
    const res = await fetch(`${BASE_URL}/films/search?query=${encodeURIComponent(query)}`)
    return handleResponse(res)
}