package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionAllowListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionOfferedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFeatureSettingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowList\":{\"enabled\": true}" + ","
            + "\"compatibleLlms\":[\"x\"]" + "," + "\"defaultGitlabModel\":{\"costIndicator\": \"x\"}" + ","
            + "\"feature\":\"x\"" + "," + "\"gitlabModel\":{\"costIndicator\": \"x\"}" + "," + "\"mainFeature\":\"x\""
            + "," + "\"pinnedGitlabModel\":{\"costIndicator\": \"x\"}" + "," + "\"provider\":\"x\"" + ","
            + "\"releaseState\":\"x\"" + "," + "\"selfHostedModel\":{\"apiToken\": \"x\"}" + "," + "\"title\":\"x\""
            + ","
            + "\"validGitlabModels\":{\"nodes\": [{\"costIndicator\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"validModels\":{\"nodes\": [{\"apiToken\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabAiFeatureSettingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowList(GitLabAiModelSelectionAllowListSelector::enabled));
        values.add(selector.compatibleLlms());
        values.add(selector.defaultGitlabModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.feature());
        values.add(selector.gitlabModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.mainFeature());
        values.add(selector.pinnedGitlabModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.provider());
        values.add(selector.releaseState());
        values.add(selector.selfHostedModel(GitLabAiSelfHostedModelSelector::apiToken));
        values.add(selector.title());
        values.add(
                selector.validGitlabModels(Paging.first(1), GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.validModels(Paging.first(1), GitLabAiSelfHostedModelSelector::apiToken));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFeatureSettingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFeatureSettingSelectorImpl::new,
                GitLabAiFeatureSettingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        List.of("x"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null));
    }
}
