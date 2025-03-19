package com.example.myapplication;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

public class ApiHandler {
//Api Nalozi
    public void registerUser(String name, String email, String password, Context context) {
        String url = "http://10.0.2.2:3000/items";
        JSONObject postData = new JSONObject();

        try {

            postData.put("name", name);
            postData.put("email", email);
            postData.put("password", password);
            postData.put("dogadjaji", new JSONArray());
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                url,
                postData,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley", "Response: " + response.toString());
                        Toast.makeText(context, "Registered Successfully", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley", "Error: " + error.toString());
                        Toast.makeText(context, "Registration Failed", Toast.LENGTH_SHORT).show();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };


        VolleySingleton.getInstance(context).addToRequestQueue(jsonObjectRequest);
    }

    public void updateItem(String id, String name, String email, String password, ArrayList<Dogadjaj> dogadjaji, Context context) {
        String url = "http://10.0.2.2:3000/items/" + id;

        JSONObject putData = new JSONObject();
        try {
            putData.put("name", name);
            putData.put("email", email);
            putData.put("password", password);

            JSONArray dogadjajiArray = new JSONArray();
            for (Dogadjaj dogadjaj : dogadjaji) {
                JSONObject dogadjajJson = new JSONObject();
                dogadjajJson.put("organizator", dogadjaj.getOrganizator());
                dogadjajJson.put("datum", dogadjaj.getDatum());
                dogadjajJson.put("vreme", dogadjaj.getVreme());
                dogadjajJson.put("opis", dogadjaj.getOpis());
                dogadjajJson.put("adresa", dogadjaj.getAdresa());
                dogadjajiArray.put(dogadjajJson);
            }
            putData.put("dogadjaji", dogadjajiArray);
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                putData,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley", "Response: " + response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(context, "Failed to update item", Toast.LENGTH_SHORT).show();
                        Log.e("Volley", "Error: " + error.toString());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };

        VolleySingleton.getInstance(context).addToRequestQueue(jsonObjectRequest);
    }

    public void getUsers(ArrayList<Nalog> nalozi,Context context){
        String url = "http://10.0.2.2:3000/items";
        RequestQueue queue = Volley.newRequestQueue(context);

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                nalozi.clear();
                for(int i = 0;i < response.length();i++){
                    try {
                        JSONObject nalog = response.getJSONObject(i);
                        String id = nalog.optString("id", "");
                        String name = nalog.optString("name", "");
                        String email = nalog.optString("email", "");
                        String password = nalog.optString("password", "");
                        String slika = nalog.optString("slika", "");

                        ArrayList<Dogadjaj> likes = new ArrayList<>();
                        JSONArray dogadjajiArray = nalog.optJSONArray("dogadjaji");

                        if (dogadjajiArray != null) {
                            for (int j = 0; j < dogadjajiArray.length(); j++) {
                                try {
                                    JSONObject dogadjajJson = dogadjajiArray.getJSONObject(j);

                                    String idD = dogadjajJson.optString("id","");
                                    String organizator = dogadjajJson.optString("organizator", "");
                                    String datum = dogadjajJson.optString("datum", "");
                                    String vreme = dogadjajJson.optString("vreme", "");
                                    String opis = dogadjajJson.optString("opis", "");
                                    String adresa = dogadjajJson.optString("adresa", "");
                                    String kategorija = dogadjajJson.optString("kategorija", "");

                                    likes.add(new Dogadjaj(idD,organizator, datum, vreme, opis, adresa,kategorija));
                                } catch (Exception e) {
                                    Log.e("Volley", "Error parsing Dogadjaj: ", e);
                                }
                            }
                        }
                        nalozi.add(new Nalog(name, email, password, id, likes,slika));
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        });
        VolleySingleton.getInstance(context).addToRequestQueue(jsonArrayRequest);
    }

    // Api dogadjaji
    public void getDogadjaji(ArrayList<Dogadjaj> dogadjaji, Context context) {
        String url = "http://10.0.2.2:1000/items";

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        dogadjaji.clear();
                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject dogadjaj = response.getJSONObject(i);

                                String id = dogadjaj.optString("id", "");
                                String organizator = dogadjaj.optString("organizator", "");
                                String datum = dogadjaj.optString("datum", "");
                                String vreme = dogadjaj.optString("vreme", "");
                                String opis = dogadjaj.optString("opis", "");
                                String adresa = dogadjaj.optString("adresa", "");
                                String kategorija = dogadjaj.optString("kategorija", "");

                                dogadjaji.add(new Dogadjaj(id, organizator, datum, vreme, opis, adresa,kategorija));
                            } catch (JSONException e) {
                                Log.e("Volley", "Error parsing Dogadjaj: ", e);
                            }
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley", "Error fetching Dogadjaji: " + error.toString());
                    }
                });

        VolleySingleton.getInstance(context).addToRequestQueue(jsonArrayRequest);
    }
    public void addDogadjaj(String organizator, String datum, String vreme, String opis, String adresa,String kategorija, Context context) {
        String url = "http://10.0.2.2:1000/items";
        JSONObject postData = new JSONObject();

        try {
            postData.put("organizator", organizator);
            postData.put("datum", datum);
            postData.put("vreme", vreme);
            postData.put("opis", opis);
            postData.put("adresa", adresa);
            postData.put("kategorija", kategorija);
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                url,
                postData,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley", "Response: " + response.toString());
                        Toast.makeText(context, "Dogadjaj Uspesno Kreiran", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley", "Error: " + error.toString());
                        Toast.makeText(context, "Kreiranje Dogadjaja nije uspelo", Toast.LENGTH_SHORT).show();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };


        VolleySingleton.getInstance(context).addToRequestQueue(jsonObjectRequest);
    }

    public void deleteDogadjaj(String id, final Context context) {
        String url = "http://10.0.2.2:1000/items/" + id; // Replace with your API URL
        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.DELETE,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Toast.makeText(context, "Item deleted successfully", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        String errorMsg = "Error: " + (error.networkResponse != null
                                ? new String(error.networkResponse.data)
                                : error.toString());

                        Log.e("DELETE_ERROR", errorMsg);
                    }
                }
        );
        VolleySingleton.getInstance(context).addToRequestQueue(request);
    }


}
