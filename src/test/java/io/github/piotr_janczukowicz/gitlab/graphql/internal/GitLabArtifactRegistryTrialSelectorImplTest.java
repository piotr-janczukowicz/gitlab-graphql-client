package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialCreditsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialNotEligibleReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialOfferSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryTrialSelectorImplTest {

    private static final String RESPONSE = "{" + "\"credits\":{\"remaining\": 1.5}" + ","
            + "\"expiresOn\":\"2024-05-01\"" + "," + "\"notEligibleReason\":\"NO_TOP_LEVEL_GROUP\"" + ","
            + "\"offer\":{\"durationDays\": 1}" + "," + "\"state\":\"ELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryTrialSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.credits(GitLabArtifactRegistryTrialCreditsSelector::remaining));
        values.add(selector.expiresOn());
        values.add(selector.notEligibleReason());
        values.add(selector.offer(GitLabArtifactRegistryTrialOfferSelector::durationDays));
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryTrialSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryTrialSelectorImpl::new,
                GitLabArtifactRegistryTrialSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1.5,
                        LocalDate.of(2024, 5, 1),
                        GitLabArtifactRegistryTrialNotEligibleReason.NO_TOP_LEVEL_GROUP,
                        1,
                        GitLabArtifactRegistryTrialState.ELIGIBLE);
    }
}
