package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelinePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminPipeline\":true" + "," + "\"cancelPipeline\":true" + ","
            + "\"destroyPipeline\":true" + "," + "\"updatePipeline\":true" + "}";

    private static List<Object> readWithArguments(final GitLabPipelinePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminPipeline());
        values.add(selector.cancelPipeline());
        values.add(selector.destroyPipeline());
        values.add(selector.updatePipeline());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelinePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelinePermissionsSelectorImpl::new,
                GitLabPipelinePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true);
    }
}
