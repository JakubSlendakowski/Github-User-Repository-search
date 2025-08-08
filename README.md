# Github User Repository search
This Java application allows users to explore GitHub repositories for a given username. It fetches and displays:
- All non-forked repositories for the specified user
- Branches for each repository and its last commit SHA for each branch.


#Features

-Fetches repository data from GitHub's public API
-Filters out forked repositories
-Displays branch information including last commit SHA
-Handles errors for non-existent users (404)

#Prerequisites
- Java 8 or higher
- Maven for dependency management

Dependencies: org.json for parsing JSON files

#How to Use:
1. Run the application
2. Enter a GitHub username when prompted
3. The application will display:
- All non-forked repositories for that user
- Branches for each repository
- Last commit SHA for each branch

# Example Output

Enter username
octocat

Repositories for octocat:

Repository 1
Name: Hello-World
Branch 1
Branch Name: master
Last commit Sha: 7fd1a60b01f91b314f59955a4e4d4e80d8edf11d

#Error Handling
The Application will display an error message if: 
-The specified GitHub user does not exist.
-There are network connectivity issues
-GitHub API rate limits are exceeded

#Limitations
-Only shows non-forked repositories
-Basic authentication is not implemented (may hit GitHub API rate limits)
-Limited error handling for various edge cases

#Future Enhancements
- Add pagination support for users with huge repository repertoire
- Implement caching to reduce API calls
- Add more detailed commit information
- Support for private repositories with authentication
