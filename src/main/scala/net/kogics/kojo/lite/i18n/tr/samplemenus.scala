/*
 * Copyright (C) 2026
 *   Bulent Basaran <ben@scala.org> https://github.com/bulent2k2
 *
 * The contents of this file are subject to the GNU General Public License
 * Version 3 (the "License"); you may not use this file
 * except in compliance with the License. You may obtain a copy of
 * the License at http://www.gnu.org/copyleft/gpl.html
 *
 * Software distributed under the License is distributed on an "AS
 * IS" basis, WITHOUT WARRANTY OF ANY KIND, either express or
 * implied. See the License for the specific language governing
 * rights and limitations under the License.
 *
 */
package net.kogics.kojo.lite.i18n.tr

import java.awt.event.ActionEvent
import java.awt.event.ActionListener
import javax.swing.JMenu
import javax.swing.JMenuItem

/** Menu entries for the samples that exist only in Turkish (under samples/tr/, with no English counterpart).
  * AppMenu calls these only when the UI language is Turkish: in any other language a click would fail with
  * "Resource ... should exist". They live here rather than in AppMenu so that the shared upstream file carries
  * one-line hooks, and the labels are plain Turkish rather than Bundle keys for the same reason. `run` loads a
  * sample by its file name (AppMenu passes its `loadAndRunLocalizedResource("/samples/", _)`). */
object SampleMenus {
  private def item(label: String, file: String, run: String => Unit): JMenuItem = {
    val menuItem = new JMenuItem(label)
    menuItem.addActionListener(new ActionListener {
      def actionPerformed(ev: ActionEvent): Unit = run(file)
    })
    menuItem
  }

  /** Samples > "Arama ve Eniyileme": the same packing problem solved two ways. */
  def addSearch(samplesMenu: JMenu, newMenu: String => JMenu, run: String => Unit): Unit = {
    val searchMenu = newMenu("Arama ve Eniyileme")
    searchMenu.add(item("Aceleci Yerleştirme", "aceleci-yerlestirme.kojo", run))
    searchMenu.add(item("Benzetimli Tavlama", "benzetimli-tavlama.kojo", run))
    samplesMenu.add(searchMenu)
  }

  /** Samples > Games: Conway's Game of Life, drawn with the mouse and driven by on-screen buttons. */
  def addGames(gamesMenu: JMenu, run: String => Unit): Unit = {
    gamesMenu.add(item("Hayat Oyunu", "hayat-oyunu.kojo", run))
  }
}
