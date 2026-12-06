package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastProfileBranchSelectorImplTest {

    private static final String RESPONSE = "{" + "\"exists\":true" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDastProfileBranchSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.exists());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastProfileBranchSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastProfileBranchSelectorImpl::new,
                GitLabDastProfileBranchSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x");
    }
}
