package PoolGame.config;

import PoolGame.GameManager;
import PoolGame.objects.Pocket;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Reads in pocket section of JSON. */
public class PocketReader implements Reader{
    /**
     * Parses the JSON file. and build each pocket
     *
     * @param path        The path to the JSON file.
     * @param gameManager The game manager.
     */
    @Override
    public void parse(String path, GameManager gameManager) {
        JSONParser parser = new JSONParser();
        try {

            List<Pocket> pockets = new ArrayList<Pocket>();

            Object object = parser.parse(new FileReader(path));

            JSONObject jsonObject = (JSONObject) object;

            JSONObject jsonTable = (JSONObject) jsonObject.get("Table");

            JSONArray jsonPockets = (JSONArray) jsonTable.get("pockets");


            for (Object obj : jsonPockets) {
                JSONObject jsonPocket = (JSONObject) obj;

                Double positionX = (Double) ((JSONObject) jsonPocket.get("position")).get("x");
                Double positionY = (Double) ((JSONObject) jsonPocket.get("position")).get("y");

                Double rad = (Double) jsonPocket.get("radius");

                pockets.add(new Pocket(positionX, positionY, rad));

            }

            gameManager.getTable().setPockets(pockets);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
