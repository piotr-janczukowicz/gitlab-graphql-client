package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiConfigNeedSelectorImplTest {

    private static final String RESPONSE = "{" + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigNeedSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigNeedSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiConfigNeedSelectorImpl::new, GitLabCiConfigNeedSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
