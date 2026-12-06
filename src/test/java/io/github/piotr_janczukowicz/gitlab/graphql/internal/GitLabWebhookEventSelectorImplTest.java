package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookEventHeaderTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWebhookEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"executionDuration\":1.5" + "," + "\"id\":\"x\"" + "," + "\"internalErrorMessage\":\"x\"" + ","
            + "\"oversize\":true" + "," + "\"requestData\":\"x\"" + "," + "\"requestHeaders\":[{\"name\": \"x\"}]" + ","
            + "\"responseBody\":\"x\"" + "," + "\"responseHeaders\":[{\"name\": \"x\"}]" + ","
            + "\"responseStatus\":\"x\"" + "," + "\"trigger\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabWebhookEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.executionDuration());
        values.add(selector.id());
        values.add(selector.internalErrorMessage());
        values.add(selector.oversize());
        values.add(selector.requestData());
        values.add(selector.requestHeaders(GitLabWebhookEventHeaderTypeSelector::name));
        values.add(selector.responseBody());
        values.add(selector.responseHeaders(GitLabWebhookEventHeaderTypeSelector::name));
        values.add(selector.responseStatus());
        values.add(selector.trigger());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWebhookEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabWebhookEventSelectorImpl::new, GitLabWebhookEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1.5,
                        "x",
                        "x",
                        true,
                        "x",
                        List.of("x"),
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        "x");
    }
}
