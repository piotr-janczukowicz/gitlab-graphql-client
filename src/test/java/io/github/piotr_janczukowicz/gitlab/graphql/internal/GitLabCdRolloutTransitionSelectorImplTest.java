package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutTransitionState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdRolloutTransitionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"event\":\"x\""
            + "," + "\"fromState\":\"INITIAL\"" + "," + "\"id\":\"x\"" + "," + "\"onBehalfOf\":\"x\"" + ","
            + "\"principal\":\"x\"" + "," + "\"principalUser\":{\"active\": true}" + "," + "\"reason\":\"x\"" + ","
            + "\"resolutionReason\":\"x\"" + "," + "\"toState\":\"INITIAL\"" + "," + "\"triggeredBy\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCdRolloutTransitionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.event());
        values.add(selector.fromState());
        values.add(selector.id());
        values.add(selector.onBehalfOf());
        values.add(selector.principal());
        values.add(selector.principalUser(GitLabUserCoreSelector::active));
        values.add(selector.reason());
        values.add(selector.resolutionReason());
        values.add(selector.toState());
        values.add(selector.triggeredBy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdRolloutTransitionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdRolloutTransitionSelectorImpl::new,
                GitLabCdRolloutTransitionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        GitLabCdRolloutTransitionState.INITIAL,
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        GitLabCdRolloutTransitionState.INITIAL,
                        "x");
    }
}
