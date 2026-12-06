package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffPositionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffRefsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDiffPositionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"diffRefs\":{\"baseSha\": \"x\"}" + "," + "\"filePath\":\"x\"" + "," + "\"height\":1" + ","
                    + "\"newLine\":1" + "," + "\"newPath\":\"x\"" + "," + "\"oldLine\":1" + "," + "\"oldPath\":\"x\""
                    + "," + "\"positionType\":\"text\"" + "," + "\"width\":1" + "," + "\"x\":1" + "," + "\"y\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDiffPositionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.diffRefs(GitLabDiffRefsSelector::baseSha));
        values.add(selector.filePath());
        values.add(selector.height());
        values.add(selector.newLine());
        values.add(selector.newPath());
        values.add(selector.oldLine());
        values.add(selector.oldPath());
        values.add(selector.positionType());
        values.add(selector.width());
        values.add(selector.x());
        values.add(selector.y());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDiffPositionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDiffPositionSelectorImpl::new, GitLabDiffPositionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1, 1, "x", 1, "x", GitLabDiffPositionType.TEXT, 1, 1, 1);
    }
}
