package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFeatureSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelProvider;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelReleaseState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiSelfHostedModelSelectorImplTest {

    private static final String RESPONSE = "{" + "\"apiToken\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"endpoint\":\"x\"" + ","
            + "\"featureSettings\":{\"nodes\": [{\"compatibleLlms\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"hasApiToken\":true" + "," + "\"iamRole\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"identifier\":\"x\"" + "," + "\"model\":\"x\"" + "," + "\"modelDisplayName\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"provider\":\"API\"" + "," + "\"releaseState\":\"EXPERIMENTAL\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiSelfHostedModelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.apiToken());
        values.add(selector.createdAt());
        values.add(selector.endpoint());
        values.add(selector.featureSettings(Paging.first(1), GitLabAiFeatureSettingSelector::compatibleLlms));
        values.add(selector.hasApiToken());
        values.add(selector.iamRole());
        values.add(selector.id());
        values.add(selector.identifier());
        values.add(selector.model());
        values.add(selector.modelDisplayName());
        values.add(selector.name());
        values.add(selector.provider());
        values.add(selector.releaseState());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiSelfHostedModelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiSelfHostedModelSelectorImpl::new,
                GitLabAiSelfHostedModelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        new Connection<>(List.of(List.of("x")), false, null),
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabAiSelfHostedModelProvider.API,
                        GitLabAiSelfHostedModelReleaseState.EXPERIMENTAL,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
