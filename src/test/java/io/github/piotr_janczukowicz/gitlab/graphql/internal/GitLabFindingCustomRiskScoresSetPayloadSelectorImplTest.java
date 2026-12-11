package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingCustomRiskScoresSetErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabFindingCustomRiskScoresSetPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"assigned\":1" + "," + "\"errors\":[{\"code\": \"x\"}]" + ","
            + "\"removed\":1" + "," + "\"skipped\":1" + "}";

    private static List<Object> readWithArguments(final GitLabFindingCustomRiskScoresSetPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assigned());
        values.add(selector.errors(GitLabFindingCustomRiskScoresSetErrorSelector::code));
        values.add(selector.removed());
        values.add(selector.skipped());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabFindingCustomRiskScoresSetPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabFindingCustomRiskScoresSetPayloadSelectorImpl::new,
                GitLabFindingCustomRiskScoresSetPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, List.of("x"), 1, 1);
    }
}
