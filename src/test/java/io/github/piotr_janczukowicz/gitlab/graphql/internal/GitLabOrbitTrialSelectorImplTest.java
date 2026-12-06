package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialCreditsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialOfferSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitTrialSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"credits\":{\"remaining\": 1.5}" + "," + "\"expiresOn\":\"2024-05-01\"" + ","
                    + "\"offer\":{\"durationDays\": 1}" + "," + "\"state\":\"ELIGIBLE\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitTrialSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.credits(GitLabOrbitTrialCreditsSelector::remaining));
        values.add(selector.expiresOn());
        values.add(selector.offer(GitLabOrbitTrialOfferSelector::durationDays));
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitTrialSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabOrbitTrialSelectorImpl::new, GitLabOrbitTrialSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, LocalDate.of(2024, 5, 1), 1, GitLabOrbitTrialState.ELIGIBLE);
    }
}
