package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicPermissionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"adminEpic\":true" + "," + "\"adminEpicRelation\":true" + "," + "\"awardEmoji\":true" + ","
                    + "\"createEpic\":true" + "," + "\"createNote\":true" + "," + "\"destroyEpic\":true" + ","
                    + "\"readEpic\":true" + "," + "\"readEpicIid\":true" + "," + "\"updateEpic\":true" + "}";

    private static List<Object> readWithArguments(final GitLabEpicPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminEpic());
        values.add(selector.adminEpicRelation());
        values.add(selector.awardEmoji());
        values.add(selector.createEpic());
        values.add(selector.createNote());
        values.add(selector.destroyEpic());
        values.add(selector.readEpic());
        values.add(selector.readEpicIid());
        values.add(selector.updateEpic());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEpicPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEpicPermissionsSelectorImpl::new,
                GitLabEpicPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true, true, true, true);
    }
}
