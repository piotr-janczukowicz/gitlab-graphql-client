package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowCheckpointWriteSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"channel\":\"x\"" + "," + "\"data\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"idx\":1" + ","
                    + "\"task\":\"x\"" + "," + "\"threadTs\":\"x\"" + "," + "\"writeType\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowCheckpointWriteSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.channel());
        values.add(selector.data());
        values.add(selector.id());
        values.add(selector.idx());
        values.add(selector.task());
        values.add(selector.threadTs());
        values.add(selector.writeType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowCheckpointWriteSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowCheckpointWriteSelectorImpl::new,
                GitLabDuoWorkflowCheckpointWriteSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", 1, "x", "x", "x");
    }
}
