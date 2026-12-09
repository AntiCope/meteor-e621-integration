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
        // default tags to help make it work, NativeImage seems to only take pngs (make sure to include following space)
        // order:random type:png
        String defaultTags = "order%3Arandom%20type%3Apng%20";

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
                        .get("jpg").getAsString();

                return url;
            } else if (size == Size.sample) {
                String url = postData
                        .getAsJsonObject("sample")
                        .get("jpg").getAsString();

                return url;
            }
        }
        return null;
    }
}
