package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabResourceQuotasSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cpu\":\"x\"" + "," + "\"memory\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabResourceQuotasSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cpu());
        values.add(selector.memory());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabResourceQuotasSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabResourceQuotasSelectorImpl::new,
                GitLabResourceQuotasSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
