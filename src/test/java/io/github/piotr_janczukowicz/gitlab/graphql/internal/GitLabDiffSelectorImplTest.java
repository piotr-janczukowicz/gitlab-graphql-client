package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDiffSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aMode\":\"x\"" + "," + "\"bMode\":\"x\"" + ","
            + "\"collapsed\":\"x\"" + "," + "\"deletedFile\":\"x\"" + "," + "\"diff\":\"x\"" + "," + "\"newFile\":\"x\""
            + "," + "\"newPath\":\"x\"" + "," + "\"oldPath\":\"x\"" + "," + "\"renamedFile\":\"x\"" + ","
            + "\"tooLarge\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDiffSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aMode());
        values.add(selector.bMode());
        values.add(selector.collapsed());
        values.add(selector.deletedFile());
        values.add(selector.diff());
        values.add(selector.newFile());
        values.add(selector.newPath());
        values.add(selector.oldPath());
        values.add(selector.renamedFile());
        values.add(selector.tooLarge());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDiffSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDiffSelectorImpl::new, GitLabDiffSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x", "x", "x", "x");
    }
}
