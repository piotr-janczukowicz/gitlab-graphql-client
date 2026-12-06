package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutGateState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdRolloutGateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"reason\":\"x\""
            + "," + "\"resolutionReason\":\"x\"" + "," + "\"resolvedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"resolvedBy\":{\"active\": true}" + "," + "\"state\":\"PENDING\"" + ","
            + "\"step\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCdRolloutGateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.reason());
        values.add(selector.resolutionReason());
        values.add(selector.resolvedAt());
        values.add(selector.resolvedBy(GitLabUserCoreSelector::active));
        values.add(selector.state());
        values.add(selector.step(GitLabCdRolloutStepSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdRolloutGateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCdRolloutGateSelectorImpl::new, GitLabCdRolloutGateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        GitLabCdRolloutGateState.PENDING,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
