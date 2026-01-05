package RtamApi;

import Response.IngestResponse;
import ScreenElementRequest.ScreenElementRequest;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

    @Component
    public class RtamApiClient {

        private final RestClient restClient;

        public RtamApiClient() {
            this.restClient = RestClient.builder()
                    .baseUrl("https://your-api-host") // move to config
                    .build();
        }

        public IngestResponse send(ScreenElementRequest req) {
            return restClient.post()
                    .uri("/api/v1/rtam/screen-elements")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(req)
                    .retrieve()
                    .body(IngestResponse.class);
        }

}
