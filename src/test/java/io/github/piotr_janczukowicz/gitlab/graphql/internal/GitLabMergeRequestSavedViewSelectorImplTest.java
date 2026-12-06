package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSavedViewPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestSavedViewSelectorImplTest {

    private static final String RESPONSE = "{" + "\"filters\":\"text\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"userPermissions\":{\"deleteSavedView\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestSavedViewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.filters());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.userPermissions(GitLabMergeRequestSavedViewPermissionsSelector::deleteSavedView));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestSavedViewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestSavedViewSelectorImpl::new,
                GitLabMergeRequestSavedViewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x", "x", true);
    }
}
