package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPushEventRefSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"name\":\"x\"" + "," + "\"type\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPushEventRefSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.name());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPushEventRefSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPushEventRefSelectorImpl::new, GitLabPushEventRefSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", "x");
    }
}
