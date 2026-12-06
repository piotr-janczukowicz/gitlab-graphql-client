package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobFileTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBlobSearchSelectorImplTest {

    private static final String RESPONSE = "{" + "\"durationS\":1.5" + "," + "\"fileCount\":1" + ","
            + "\"files\":[{\"blameUrl\": \"x\"}]" + "," + "\"matchCount\":1" + "," + "\"perPage\":1" + ","
            + "\"searchLevel\":\"PROJECT\"" + "," + "\"searchType\":\"BASIC\"" + "}";

    private static List<Object> readWithArguments(final GitLabBlobSearchSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.durationS());
        values.add(selector.fileCount());
        values.add(selector.files(GitLabSearchBlobFileTypeSelector::blameUrl));
        values.add(selector.matchCount());
        values.add(selector.perPage());
        values.add(selector.searchLevel());
        values.add(selector.searchType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBlobSearchSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBlobSearchSelectorImpl::new, GitLabBlobSearchSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(1.5, 1, List.of("x"), 1, 1, GitLabSearchLevel.PROJECT, GitLabSearchType.BASIC);
    }
}
