package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Scanner;
import org.json.JSONArray;
import org.json.JSONObject;

public final class App {
    private App() {
    }
    
    public static void main(String[] args) {
        try {

            //Get User input data
            Scanner userNameData = new Scanner(System.in);
            System.out.println("Enter username");
            String userName = userNameData.nextLine();
            userNameData.close();
            URL url = new URL("https://api.github.com/users/" + userName + "/repos");

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            int responseCode = conn.getResponseCode();
            
            if (responseCode == 404) {
                //throw an exception for when the User does not exist
                throw new RuntimeException("Status: " + responseCode +"\n" + "Message: The User does not exist." );
            } else
            
            
            {  //Reads the stream from the get command and puts it in a string
                  BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();
                
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();
//Writes Repos to an array
                JSONArray repos = new JSONArray(response.toString());
                ArrayList<JSONObject> repoList = new ArrayList<>();

                System.out.println("\nRepositories for " + userName + ":");
                for (int i = 0; i < repos.length(); i++) {

                    //loop for pulling in the repo 
                    JSONObject repo = repos.getJSONObject(i);
                    //this part checks if the repo is a fork, if it isnt then it continues
                    if (repo.getBoolean("fork")) {
                        continue;
                    }
                    repoList.add(repo);

                    // Gets branches for this repo, most namaes are just with an affix "b" for the fact I am reusing the code
                    URL urli = new URL("https://api.github.com/repos/" + userName + "/" + repo.getString("name") + "/branches");
                    HttpURLConnection connB = (HttpURLConnection) urli.openConnection();
                    connB.setRequestMethod("GET");
                    connB.connect();
                    
                    BufferedReader inb = new BufferedReader(new InputStreamReader(connB.getInputStream()));
                    String inputLineb;
                    StringBuilder responseb = new StringBuilder();
                    //filtering out null responses and appending the branch data into my input line
                    while ((inputLineb = inb.readLine()) != null) {
                        responseb.append(inputLineb);
                    }
                    inb.close();
                    
                    JSONArray branches = new JSONArray(responseb.toString());
                    ArrayList<JSONObject> branchList = new ArrayList<>();

                    System.out.println("\nRepository " + (i+1));
                    System.out.println("Name: " + repo.getString("name"));
                    
                    for (int j = 0; j < branches.length(); j++) {
                        //branch and commit loop for getting the branch's name and sha
                        JSONObject branch = branches.getJSONObject(j);
                        JSONObject commit = branch.getJSONObject("commit");
                        String sha = commit.getString("sha");
                        branchList.add(branch);

                        System.out.println("Branch " + (j+1));
                        System.out.println("Branch Name: " + branch.getString("name")); 
                        System.out.println("Last commit Sha: " + sha);          
                    }

                    // ^its a double loop for the sake of grabbing the branches and stacking them under the repository's name.`
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
