package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskRating;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRiskScoreByProjectSelectorImplTest {

    private static final String RESPONSE = "{" + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"rating\":\"LOW\"" + "," + "\"score\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabRiskScoreByProjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.rating());
        values.add(selector.score());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRiskScoreByProjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRiskScoreByProjectSelectorImpl::new,
                GitLabRiskScoreByProjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, GitLabRiskRating.LOW, 1.5);
    }
}
