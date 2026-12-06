package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitDataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"commit\":{\"authorEmail\": \"x\"}" + ","
            + "\"commitData\":{\"ageMapClass\": \"x\"}" + "," + "\"lineno\":1" + "," + "\"lines\":[\"x\"]" + ","
            + "\"previousPath\":\"x\"" + "," + "\"span\":1" + "}";

    private static List<Object> readWithArguments(final GitLabGroupsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commit(GitLabCommitSelector::authorEmail));
        values.add(selector.commitData(GitLabCommitDataSelector::ageMapClass));
        values.add(selector.lineno());
        values.add(selector.lines());
        values.add(selector.previousPath());
        values.add(selector.span());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupsSelectorImpl::new, GitLabGroupsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1, List.of("x"), "x", 1);
    }
}
