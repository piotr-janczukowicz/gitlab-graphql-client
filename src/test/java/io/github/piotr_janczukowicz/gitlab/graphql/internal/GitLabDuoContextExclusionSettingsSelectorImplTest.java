package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoContextExclusionSettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"exclusionRules\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabDuoContextExclusionSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.exclusionRules());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoContextExclusionSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoContextExclusionSettingsSelectorImpl::new,
                GitLabDuoContextExclusionSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
