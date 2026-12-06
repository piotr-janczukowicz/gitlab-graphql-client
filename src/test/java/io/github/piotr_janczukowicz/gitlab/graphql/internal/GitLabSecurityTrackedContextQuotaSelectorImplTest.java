package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityTrackedContextQuotaSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"explicitlySet\":true" + "," + "\"limit\":1" + "," + "\"remaining\":1" + "," + "\"usage\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityTrackedContextQuotaSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.explicitlySet());
        values.add(selector.limit());
        values.add(selector.remaining());
        values.add(selector.usage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityTrackedContextQuotaSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityTrackedContextQuotaSelectorImpl::new,
                GitLabSecurityTrackedContextQuotaSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, 1, 1, 1);
    }
}
