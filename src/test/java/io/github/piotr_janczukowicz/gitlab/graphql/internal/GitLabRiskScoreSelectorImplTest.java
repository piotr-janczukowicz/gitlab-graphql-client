package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskRating;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskScoreByProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAverageScoreFactorSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRiskScoreSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"byProject\":{\"nodes\": [{\"rating\": \"LOW\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"factors\":{\"vulnerabilitiesAverageScore\": {\"factor\": 1.5}}" + "," + "\"projectCount\":1"
            + "," + "\"rating\":\"LOW\"" + "," + "\"score\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabRiskScoreSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.byProject(Paging.first(1), GitLabRiskScoreByProjectSelector::rating));
        values.add(selector.factors(
                child -> child.vulnerabilitiesAverageScore(GitLabVulnerabilityAverageScoreFactorSelector::factor)));
        values.add(selector.projectCount());
        values.add(selector.rating());
        values.add(selector.score());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRiskScoreSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabRiskScoreSelectorImpl::new, GitLabRiskScoreSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabRiskRating.LOW), false, null),
                        1.5,
                        1,
                        GitLabRiskRating.LOW,
                        1.5);
    }
}
