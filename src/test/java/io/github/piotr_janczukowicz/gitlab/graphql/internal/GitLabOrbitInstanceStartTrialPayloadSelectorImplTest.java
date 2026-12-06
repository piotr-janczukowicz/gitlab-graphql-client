package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitInstanceStartTrialPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"access\":{\"reason\": \"FREE_PLAN\"}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitInstanceStartTrialPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.access(GitLabOrbitAccessSelector::reason));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitInstanceStartTrialPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitInstanceStartTrialPayloadSelectorImpl::new,
                GitLabOrbitInstanceStartTrialPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabOrbitAccessReason.FREE_PLAN, "x", List.of("x"));
    }
}
