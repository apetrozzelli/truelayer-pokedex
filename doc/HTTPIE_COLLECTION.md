# You can use this HTTPie collection to test the project with HTTPie desktop

See also [HTTPie Desktop import](https://httpie.io/docs/desktop/httpie-desktop-import).

```
{
  "meta": {
    "format": "httpie",
    "version": "1.0.0",
    "contentType": "collection",
    "schema": "https://schema.httpie.io/1.0.0.json",
    "docs": "https://httpie.io/r/help/export-from-httpie",
    "source": "HTTPie Desktop 2025.2.0"
  },
  "entry": {
    "name": "Pokedex",
    "icon": {
      "name": "hammer",
      "color": "pink"
    },
    "auth": {
      "type": "none"
    },
    "requests": [
      {
        "name": "Endpoint 1 - Basic Pokemon Information",
        "url": "http://localhost:5000/pokemon/mewtwo",
        "method": "GET",
        "headers": [],
        "queryParams": [],
        "pathParams": [],
        "auth": {
          "type": "inherited"
        },
        "body": {
          "type": "none",
          "file": {
            "name": ""
          },
          "text": {
            "value": "",
            "format": "application/json"
          },
          "form": {
            "isMultipart": false,
            "fields": []
          },
          "graphql": {
            "query": "",
            "variables": ""
          }
        }
      },
      {
        "name": "Endpoint 2 - Translated Pokemon Description",
        "url": "http://localhost:5000/pokemon/translated/mewtwo",
        "method": "GET",
        "headers": [],
        "queryParams": [],
        "pathParams": [],
        "auth": {
          "type": "inherited"
        },
        "body": {
          "type": "none",
          "file": {
            "name": ""
          },
          "text": {
            "value": "",
            "format": "application/json"
          },
          "form": {
            "isMultipart": false,
            "fields": []
          },
          "graphql": {
            "query": "",
            "variables": ""
          }
        }
      }
    ]
  }
}
```