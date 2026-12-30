package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSoftwareFactoryStageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"key\":\"x\"" + "," + "\"status\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectSoftwareFactoryStageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.key());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSoftwareFactoryStageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectSoftwareFactoryStageSelectorImpl::new,
                GitLabProjectSoftwareFactoryStageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
