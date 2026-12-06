package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAccessTokenLegacyScopeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAccessTokenLegacyScopeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAccessTokenLegacyScopeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAccessTokenLegacyScopeSelectorImpl::new,
                GitLabAccessTokenLegacyScopeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
