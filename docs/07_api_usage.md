# API Usage

## Provider
The Movie Database (TMDB)
https://www.themoviedb.org/documentation/api

## Authentication
Requires an API key passed as a query parameter: `api_key=YOUR_KEY`

## Endpoint Used
Fetch a page of popular movies:
```
GET https://api.themoviedb.org/3/movie/popular?api_key={API_KEY}&language=en-US&page={page}
```

## Example Response
```json
{
  "results": [
    {
      "id": 550,
      "title": "Fight Club",
      "vote_average": 8.4,
      "poster_path": "/pB8BM7pdSp6B6Ih7QZ4DrQ3PmJK.jpg"
    },
    {
      "id": 551,
      "title": "The Matrix",
      "vote_average": 8.7,
      "poster_path": "/someOtherPath.jpg"
    }
  ]
}
```

## Poster Images
Movie posters are loaded using the base URL:
```
https://image.tmdb.org/t/p/w500{poster_path}
```

## HTTP Client
Retrofit with Gson converter factory.
Defined in `:core` module in `ApiService.kt`.

## Key Notes
- Two random movies are picked from the results list each round.
- The app compares `vote_average` of both movies to validate the player's guess.
- API calls are made from `MovieRepository` using Kotlin coroutines (suspend functions).
