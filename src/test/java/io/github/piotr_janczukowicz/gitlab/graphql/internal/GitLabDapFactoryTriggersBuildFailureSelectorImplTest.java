package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDapFactoryTriggersBuildFailureSelectorImplTest {

    private static final String RESPONSE = "{" + "\"key\":\"x\"" + "," + "\"message\":\"x\"" + "," + "\"stage\":\"x\""
            + "," + "\"triggerPaused\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDapFactoryTriggersBuildFailureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.key());
        values.add(selector.message());
        values.add(selector.stage());
        values.add(selector.triggerPaused());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDapFactoryTriggersBuildFailureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDapFactoryTriggersBuildFailureSelectorImpl::new,
                GitLabDapFactoryTriggersBuildFailureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", true);
    }
}
