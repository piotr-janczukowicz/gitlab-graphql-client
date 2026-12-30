package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemSoftwareFactorySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"canSend\":true" + "," + "\"inFactory\":true" + "," + "\"stages\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemSoftwareFactorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.canSend());
        values.add(selector.inFactory());
        values.add(selector.stages());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemSoftwareFactorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemSoftwareFactorySelectorImpl::new,
                GitLabWorkItemSoftwareFactorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, List.of("x"));
    }
}
