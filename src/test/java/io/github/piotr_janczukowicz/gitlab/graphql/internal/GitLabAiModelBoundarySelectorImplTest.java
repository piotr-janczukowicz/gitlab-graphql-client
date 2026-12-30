package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedFamilySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockedProviderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryExcludedCountrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundarySummarySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelBoundarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"blockedFamilies\":[{\"family\": \"x\"}]" + ","
            + "\"blockedModels\":[{\"baseModel\": \"x\"}]" + "," + "\"blockedProviders\":[{\"provider\": \"x\"}]" + ","
            + "\"excludedDeveloperCountries\":[{\"country\": \"x\"}]" + ","
            + "\"models\":{\"nodes\": [{\"baseModel\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"policyVersion\":1" + "," + "\"summary\":{\"allowed\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabAiModelBoundarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blockedFamilies(GitLabAiModelBoundaryBlockedFamilySelector::family));
        values.add(selector.blockedModels(GitLabAiModelBoundaryBlockedModelSelector::baseModel));
        values.add(selector.blockedProviders(GitLabAiModelBoundaryBlockedProviderSelector::provider));
        values.add(selector.excludedDeveloperCountries(GitLabAiModelBoundaryExcludedCountrySelector::country));
        values.add(selector.models(Paging.first(1), GitLabAiModelBoundaryModelSelector::baseModel));
        values.add(selector.policyVersion());
        values.add(selector.summary(GitLabAiModelBoundarySummarySelector::allowed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelBoundarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelBoundarySelectorImpl::new,
                GitLabAiModelBoundarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        List.of("x"),
                        List.of("x"),
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        1);
    }
}
