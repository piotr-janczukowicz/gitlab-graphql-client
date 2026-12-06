package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRequirementStatesCountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"archived\":1" + "," + "\"opened\":1" + "}";

    private static List<Object> readWithArguments(final GitLabRequirementStatesCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.archived());
        values.add(selector.opened());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRequirementStatesCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRequirementStatesCountSelectorImpl::new,
                GitLabRequirementStatesCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
