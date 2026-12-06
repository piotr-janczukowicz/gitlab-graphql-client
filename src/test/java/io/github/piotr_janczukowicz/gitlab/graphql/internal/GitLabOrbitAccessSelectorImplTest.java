package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTurnOnDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitAccessSelectorImplTest {

    private static final String RESPONSE = "{" + "\"reason\":\"FREE_PLAN\"" + "," + "\"state\":\"NOT_CONFIGURED\"" + ","
            + "\"trial\":{\"expiresOn\": \"2024-05-01\"}" + "," + "\"turnOnDenialReason\":\"FORBIDDEN\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitAccessSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reason());
        values.add(selector.state());
        values.add(selector.trial(GitLabOrbitTrialSelector::expiresOn));
        values.add(selector.turnOnDenialReason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitAccessSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabOrbitAccessSelectorImpl::new, GitLabOrbitAccessSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabOrbitAccessReason.FREE_PLAN,
                        GitLabOrbitAccessState.NOT_CONFIGURED,
                        LocalDate.of(2024, 5, 1),
                        GitLabOrbitTurnOnDenialReason.FORBIDDEN);
    }
}
