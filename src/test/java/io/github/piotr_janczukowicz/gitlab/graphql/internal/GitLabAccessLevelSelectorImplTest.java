package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAccessLevelSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"humanAccess\":\"x\"" + "," + "\"integerValue\":1" + "," + "\"stringValue\":\"NO_ACCESS\"" + "}";

    private static List<Object> readWithArguments(final GitLabAccessLevelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.humanAccess());
        values.add(selector.integerValue());
        values.add(selector.stringValue());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAccessLevelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAccessLevelSelectorImpl::new, GitLabAccessLevelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, GitLabAccessLevelEnum.NO_ACCESS);
    }
}
