package anticope.esixtwoone.sources;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import anticope.esixtwoone.E621Hud;
import meteordevelopment.meteorclient.utils.network.Http;

public class ESixTwoOne extends Source {
    @Override
    public void reset() {
    }

    @Override
    public String randomImage(String filter, Size size) {
        // default tag to help make it work (make sure to include following space)
        // order:random ( ~type:png ~type:jpg ~type:webp ~type:gif ) 
        String defaultTags = "order%3Arandom%20(%20~type%3Apng%20~type%3Ajpg%20~type%3Awebp%20~type%3Agif%20)%20";

        JsonArray result = Http.get("https://e621.net/posts.json?limit=1&tags=" + defaultTags + filter)
                .sendJson(JsonArray.class);

        if (result.size() <= 0) {
            E621Hud.LOG.warn("Found no posts with the given tags");
            return null;
        }
        if (result.get(0) instanceof JsonObject post) {
            JsonObject postData = post.getAsJsonObject("files");

            if (size == Size.original) {
                String url = postData
                        .getAsJsonObject("original")
                        .get("url").getAsString();

                return url;
            } else if (size == Size.preview) {
                String url = postData
                        .getAsJsonObject("preview")
                        .get("webp").getAsString();

                return url;
            } else if (size == Size.sample) {
                String url = postData
                        .getAsJsonObject("sample")
                        .get("webp").getAsString();

                return url;
            }
        }
        return null;
    }
}
