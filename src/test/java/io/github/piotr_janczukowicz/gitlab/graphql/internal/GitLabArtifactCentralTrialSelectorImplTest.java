package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialCreditsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialNotEligibleReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialOfferSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralTrialSelectorImplTest {

    private static final String RESPONSE = "{" + "\"credits\":{\"remaining\": 1.5}" + ","
            + "\"expiresOn\":\"2024-05-01\"" + "," + "\"notEligibleReason\":\"NO_TOP_LEVEL_GROUP\"" + ","
            + "\"offer\":{\"durationDays\": 1}" + "," + "\"state\":\"ELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralTrialSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.credits(GitLabArtifactCentralTrialCreditsSelector::remaining));
        values.add(selector.expiresOn());
        values.add(selector.notEligibleReason());
        values.add(selector.offer(GitLabArtifactCentralTrialOfferSelector::durationDays));
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralTrialSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralTrialSelectorImpl::new,
                GitLabArtifactCentralTrialSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1.5,
                        LocalDate.of(2024, 5, 1),
                        GitLabArtifactCentralTrialNotEligibleReason.NO_TOP_LEVEL_GROUP,
                        1,
                        GitLabArtifactCentralTrialState.ELIGIBLE);
    }
}
